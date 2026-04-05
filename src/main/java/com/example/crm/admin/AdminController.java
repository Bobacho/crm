package com.example.crm.admin;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import groovy.lang.Binding;
import groovy.lang.GroovyShell;
import groovy.util.logging.Slf4j;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
@Slf4j
public class AdminController {
	@Autowired
	private ApplicationContext context;

	private final Path pathScripts = Path.of("./scripts");

	@PostMapping("/run")
	public ResponseEntity<String> runLocalScript(@RequestParam String file) {
		if (!Files.exists(pathScripts)) {
			try {
				Files.createDirectories(pathScripts);
				System.out.println("Created 'scripts' directory. Please add .groovy files there.");
			} catch (IOException e) {
				System.err.println("Could not create directory: " + e.getMessage());
				return ResponseEntity.internalServerError().body("Could not create directory");
			}
		}

		Binding binding = new Binding();
		// Only inject user-defined beans to keep it light
		for (String beanName : context.getBeanDefinitionNames()) {
			if (!beanName.contains("org.springframework")) { // Optional filter
				binding.setVariable(beanName, context.getBean(beanName));
			}
		}
		binding.setVariable("beans", context.getBeanDefinitionNames());

		GroovyShell shell = new GroovyShell(binding);
		List<Object> results = new ArrayList<>();
		try (Stream<Path> fileStream = Files.list(pathScripts)) {
			fileStream.filter(p -> {
				if (file == null || file.isBlank()) {
					return p.toString().endsWith(".groovy");
				}
				return p.toString().matches("./scripts/" + file + ".groovy");
			})
					.forEach(path -> {
						try {
							System.out.println("--- Executing: " + path.getFileName() + " ---");
							results.add(shell.evaluate(path.toFile()));
						} catch (Exception e) {
							System.err.println("Error in " + path.getFileName() + ": " + e.getMessage());
						}
					});
		} catch (IOException e) {
			e.printStackTrace();
		}
		return ResponseEntity.ok(results.toString());
	}

	@GetMapping("panel")
	public ModelAndView panelControl(@AuthenticationPrincipal UserDetails user) {
		ModelAndView model = new ModelAndView("admin/panel");
		return model;
	}
}
