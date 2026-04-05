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
print(#class)

local controllerFile = io.open(basePath .. "/repositories/" .. class .. "Repository.java", "a")

local linesN = {}

table.insert(linesN, string.format("package %s;", package))

table.insert(linesN, "@Repository")
table.insert(linesN, string.format("public interface %sRepository extends JpaRepository<%s,%s>{", class, class, idType))

table.insert(linesN, "}")

for i = 1, #linesN do
	if controllerFile ~= nil then
		controllerFile:write(linesN[i] .. "\n")
	end
end
io.close(controllerFile)
