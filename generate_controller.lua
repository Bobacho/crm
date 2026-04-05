package.loaded["./extract_types"] = nil
local types = require("./extract_types")
local idType = ""
for i = 1, #types.attributes do
	if types.attributes[i][3] == true then
		idType = types.attributes[i][1]
	end
end

local package = types.package
local basePath = types.basePath
local class = types.class
local classLower = string.lower(class)

-- Usamos "w" para que no concatene el código viejo con el nuevo cada vez que lo corres
local controllerFile = io.open(basePath .. "/controllers/" .. class .. "Controller.java", "w")

local linesN = {}

table.insert(linesN, string.format("package %s.controllers;", package)) -- Ajustado a sub-package
table.insert(linesN, "import lombok.RequiredArgsConstructor;")
table.insert(linesN, "import org.springframework.stereotype.Controller;")
table.insert(linesN, "import org.springframework.web.bind.annotation.*;")
table.insert(linesN, "import org.springframework.web.servlet.ModelAndView;")
table.insert(linesN, "import java.util.concurrent.CompletableFuture;")
table.insert(linesN, "import java.util.List;")
table.insert(linesN, "import java.util.Optional;")
table.insert(linesN, "")

table.insert(linesN, "@Controller")
table.insert(linesN, string.format('@RequestMapping("/%ss")', classLower))
table.insert(linesN, "@RequiredArgsConstructor")
table.insert(linesN, string.format("public class %sController {", class))
table.insert(linesN, "")
table.insert(linesN, string.format("    private final %sService service;", class)) -- lowercase 'service' y final
table.insert(linesN, "")

-- GET ALL
table.insert(linesN, '    @GetMapping("")')
table.insert(linesN, string.format("    public CompletableFuture<ModelAndView> get%ss() {", class))
table.insert(linesN, string.format('        ModelAndView model = new ModelAndView("%ss/index");', classLower))
table.insert(linesN, "        return CompletableFuture.supplyAsync(() -> {")
table.insert(linesN, '            model.addObject("items", service.getAll());')
table.insert(linesN, "            return model;")
table.insert(linesN, "        });")
table.insert(linesN, "    }")

-- GET BY ID
table.insert(linesN, '    @GetMapping("/{id}")')
table.insert(linesN, string.format("    public ModelAndView get%sById(@PathVariable %s id) {", class, idType))
table.insert(linesN, string.format('        ModelAndView model = new ModelAndView("%ss/get");', classLower))
table.insert(linesN, "        Optional<" .. class .. "> item = service.getById(id);")
table.insert(linesN, "        if (item.isPresent()) {")
table.insert(linesN, '            model.addObject("item", item.get());')
table.insert(linesN, "            return model;")
table.insert(linesN, "        }")
table.insert(
	linesN,
	string.format(
		'        return new ModelAndView("%ss/error").addObject("errorMessage", "No encontrado");',
		classLower
	)
)
table.insert(linesN, "    }")

-- ADD VIEW
table.insert(linesN, '    @GetMapping("/add")')
table.insert(linesN, string.format("    public ModelAndView add%sView() {", class))
table.insert(linesN, string.format('        return new ModelAndView("%ss/insert");', classLower))
table.insert(linesN, "    }")

-- POST ADD
table.insert(linesN, '    @PostMapping("/add")')
table.insert(
	linesN,
	string.format("    public CompletableFuture<ModelAndView> add%s(@ModelAttribute %sDto item) {", class, class)
)
table.insert(linesN, string.format("        return service.add(new %s(item))", class))
table.insert(linesN, "            .thenApply(status -> {")
table.insert(linesN, '                if (status == 200) return new ModelAndView("redirect:/' .. classLower .. 's");')
table.insert(
	linesN,
	string.format(
		'                return new ModelAndView("%ss/error").addObject("errorMessage", "Error al insertar");',
		classLower
	)
)
table.insert(linesN, "            });")
table.insert(linesN, "    }")

-- EDIT VIEW
table.insert(linesN, '    @GetMapping("/edit/{id}")')
table.insert(linesN, string.format("    public ModelAndView edit%sView(@PathVariable %s id) {", class, idType))
table.insert(linesN, string.format('        ModelAndView model = new ModelAndView("%ss/edit");', classLower))
table.insert(linesN, "        Optional<" .. class .. "> item = service.getById(id);")
table.insert(linesN, "        if (item.isPresent()) {")
table.insert(linesN, '            model.addObject("item", item.get());')
table.insert(linesN, "            return model;")
table.insert(linesN, "        }")
table.insert(linesN, '        return new ModelAndView("redirect:/' .. classLower .. 's");')
table.insert(linesN, "    }")

-- POST EDIT
table.insert(linesN, '    @PostMapping("/edit/{id}")')
table.insert(
	linesN,
	string.format(
		"    public CompletableFuture<ModelAndView> edit%s(@PathVariable %s id, @ModelAttribute %sDto item) {",
		class,
		idType,
		class
	)
)
table.insert(linesN, "        return service.editById(id, item)")
table.insert(linesN, "            .thenApply(status -> {")
table.insert(linesN, '                if (status == 200) return new ModelAndView("redirect:/' .. classLower .. 's");')
table.insert(linesN, string.format('                return new ModelAndView("%ss/error");', classLower))
table.insert(linesN, "            });")
table.insert(linesN, "    }")

-- POST DELETE
table.insert(linesN, '    @PostMapping("/delete/{id}")')
table.insert(
	linesN,
	string.format("    public CompletableFuture<ModelAndView> delete%s(@PathVariable %s id) {", class, idType)
)
table.insert(linesN, "        return service.deleteById(id)")
table.insert(linesN, "            .thenApply(status -> {")
table.insert(linesN, '                if (status == 200) return new ModelAndView("redirect:/' .. classLower .. 's");')
table.insert(linesN, string.format('                return new ModelAndView("%ss/error");', classLower))
table.insert(linesN, "            });")
table.insert(linesN, "    }")

table.insert(linesN, "}")

-- Escritura en archivo
for i = 1, #linesN do
	if controllerFile ~= nil then
		controllerFile:write(linesN[i] .. "\n")
	end
end
io.close(controllerFile)
