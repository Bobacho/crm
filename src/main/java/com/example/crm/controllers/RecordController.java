package com.example.crm.controllers;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import java.util.concurrent.CompletableFuture;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.example.crm.services.*;
import com.example.crm.dto.RecordDto;
import com.example.crm.models.Columna;

@Controller
@RequestMapping("/records")
@RequiredArgsConstructor
public class RecordController {

	private final RecordService service;
	private final ColumnaService columnaService;
	private final Set<String> tipos;

	@GetMapping("")
	public CompletableFuture<ModelAndView> getRecords(Optional<Integer> metadatosId, Pageable page) {
		ModelAndView model = new ModelAndView("records/index");
		return CompletableFuture.supplyAsync(() -> {
			List<com.example.crm.models.Record> items = service.getAll(page, metadatosId);
			if (metadatosId.isPresent()) {
				model.addObject("metadatosId", metadatosId.get());
			}
			model.addObject("page", page);
			model.addObject("size", service.getSize());
			model.addObject("items", items);
			return model;
		});
	}

	@GetMapping("/{id}")
	public ModelAndView getRecordById(@PathVariable Integer id) {
		ModelAndView model = new ModelAndView("records/get");
		Optional<com.example.crm.models.Record> item = service.getById(id);
		if (item.isPresent()) {
			model.addObject("item", item.get());
			return model;
		}
		return new ModelAndView("records/error").addObject("errorMessage", "No encontrado");
	}

	@GetMapping("/add")
	public ModelAndView addRecordView(@RequestParam Optional<Integer> metadatosId) {
		ModelAndView model = new ModelAndView("records/insert");
		List<Columna> columnas = columnaService.getAll();
		if (metadatosId.isPresent()) {
			columnas = columnas.stream().filter(i -> i.getMetadatos().getId().equals(metadatosId.get())).toList();
			model.addObject("columnas", columnas);
			model.addObject("metadatosId", metadatosId.get());
			model.addObject("tipos", tipos);
		}
		return model;
	}

	@PostMapping("/add")
	public CompletableFuture<ModelAndView> addRecord(@ModelAttribute RecordDto item) {
		return service.add(new com.example.crm.models.Record(item))
				.thenApply(status -> {
					if (status == 200)
						return new ModelAndView("redirect:/records" + "?metadatosId=" + item.getIdMetadatos());
					return new ModelAndView("records/error").addObject("errorMessage", "Error al insertar");
				});
	}

	@GetMapping("/edit/{id}")
	public ModelAndView editRecordView(@PathVariable Integer id) {
		ModelAndView model = new ModelAndView("records/edit");
		Optional<com.example.crm.models.Record> item = service.getById(id);
		if (item.isPresent()) {
			model.addObject("item", item.get());
			return model;
		}
		return new ModelAndView("redirect:/records");
	}

	@PostMapping("/edit/{id}")
	public CompletableFuture<ModelAndView> editRecord(@PathVariable Integer id, @ModelAttribute RecordDto item) {
		return service.editById(id, item)
				.thenApply(status -> {
					if (status == 200)
						return new ModelAndView("redirect:/records");
					return new ModelAndView("records/error");
				});
	}

	@PostMapping("/delete/{id}")
	public CompletableFuture<ModelAndView> deleteRecord(@PathVariable Integer id) {
		return service.deleteById(id)
				.thenApply(status -> {
					if (status == 200)
						return new ModelAndView("redirect:/records");
					return new ModelAndView("records/error");
				});
	}
}
