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

local controllerFile = io.open(basePath .. "/services/" .. class .. "Service.java", "w") -- Use "w" to overwrite or "a" to append

local linesN = {}

-- Imports necesarios
table.insert(linesN, string.format("package %s;", package))
table.insert(linesN, "import lombok.RequiredArgsConstructor;")
table.insert(linesN, "import org.springframework.stereotype.Service;")
table.insert(linesN, "import org.springframework.transaction.support.TransactionTemplate;")
table.insert(linesN, "import java.util.concurrent.CompletableFuture;")
table.insert(linesN, "import java.util.concurrent.Executor;")
table.insert(linesN, "import java.util.List;")
table.insert(linesN, "import java.util.Optional;")
table.insert(linesN, "")

table.insert(linesN, "@Service")
table.insert(linesN, "@RequiredArgsConstructor")
table.insert(linesN, string.format("public class %sService {", class))
table.insert(linesN, string.format("    private final %sRepository repository;", class))
table.insert(linesN, "    private final TransactionTemplate transactionTemplate;")
table.insert(linesN, "    private final Executor dbExecutor;")

-- Métodos de consulta
table.insert(linesN, string.format("    public List<%s> getAll() { return repository.findAll(); }", class))
table.insert(
	linesN,
	string.format("    public Optional<%s> getById(%s id) { return repository.findById(id); }", class, idType)
)

-- saveAsync
table.insert(linesN, string.format("    public CompletableFuture<%s> saveAsync(%s item) {", class, class))
table.insert(linesN, "        return CompletableFuture.supplyAsync(() -> transactionTemplate.execute(status -> {")
table.insert(linesN, "            try { return repository.save(item); }")
table.insert(linesN, "            catch (Exception e) { status.setRollbackOnly(); throw e; }")
table.insert(linesN, "        }), dbExecutor);")
table.insert(linesN, "    }")

-- deleteAsync
table.insert(linesN, string.format("    public CompletableFuture<Void> deleteAsync(%s id) {", idType))
table.insert(
	linesN,
	"        return CompletableFuture.runAsync(() -> transactionTemplate.executeWithoutResult(status -> {"
)
table.insert(linesN, "            try { repository.deleteById(id); }")
table.insert(linesN, "            catch (Exception e) { status.setRollbackOnly(); throw e; }")
table.insert(linesN, "        }), dbExecutor);")
table.insert(linesN, "    }")

-- add
table.insert(linesN, string.format("    public CompletableFuture<Integer> add(%s item) {", class))
table.insert(linesN, "        return saveAsync(item).thenApply(r -> 200).exceptionally(ex -> 500);")
table.insert(linesN, "    }")

-- editById (Usando thenCompose para no bloquear)
table.insert(linesN, string.format("    public CompletableFuture<Integer> editById(%s id, %sDto dto) {", idType, class))
table.insert(
	linesN,
	string.format("        return CompletableFuture.supplyAsync(() -> getById(id), dbExecutor)", class)
)
table.insert(linesN, "            .thenCompose(r -> {")
table.insert(linesN, "                if (r.isPresent()) {")
table.insert(
	linesN,
	string.format("                    return saveAsync(new %s(dto,id)).thenApply(res -> 200);", class)
)
table.insert(linesN, "                } else {")
table.insert(linesN, "                    return CompletableFuture.completedFuture(400);")
table.insert(linesN, "                }")
table.insert(linesN, "            });")
table.insert(linesN, "    }")

-- deleteById
table.insert(linesN, string.format("    public CompletableFuture<Integer> deleteById(%s id) {", idType))
table.insert(linesN, string.format("        return CompletableFuture.supplyAsync(() -> getById(id), dbExecutor)"))
table.insert(linesN, "            .thenCompose(r -> {")
table.insert(linesN, "                if (r.isPresent()) {")
table.insert(linesN, "                    return deleteAsync(id).thenApply(v -> 200);")
table.insert(linesN, "                } else {")
table.insert(linesN, "                    return CompletableFuture.completedFuture(400);")
table.insert(linesN, "                }")
table.insert(linesN, "            });")
table.insert(linesN, "    }")

table.insert(linesN, "}")

-- Escritura final
if controllerFile ~= nil then
	for i = 1, #linesN do
		controllerFile:write(linesN[i] .. "\n")
	end
	io.close(controllerFile)
end
