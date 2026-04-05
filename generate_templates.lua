local types = require("./extract_types")
local class = types.class
local classLower = string.lower(class)
local idName = ""

-- Identificar el nombre del campo ID
for _, attr in ipairs(types.attributes) do
	if attr[3] then
		idName = attr[2]
		break
	end
end

local templateBase = types.basePath .. "/../../../../resources/templates/" .. classLower .. "s/"
print(templateBase)

local function write_file(filename, content)
	local f = io.open(templateBase .. filename, "w")
	if f then
		f:write(content)
		f:close()
		print("Generado: " .. filename)
	else
		print("Error: No se pudo crear " .. filename .. ". Asegúrate que la carpeta existe.")
	end
end

-- 1. INDEX.TPL (Listado)
local index_content = [[layout 'layout.tpl',
    pageTitle: 'Lista de ]] .. class .. [[s',
    contentBody: {
        h1('Listado de ]] .. class .. [[s')
        a(href: '/]] .. classLower .. [[s/add', class: 'btn', 'Nuevo ]] .. class .. [[')
        table {
            thead {
                tr {
]]
for _, attr in ipairs(types.attributes) do
	index_content = index_content .. "                    th('" .. attr[2]:gsub("^%l", string.upper) .. "')\n"
end
index_content = index_content
	.. [[                    th('Acciones')
                }
            }
            tbody {
                items.each { item ->
                    tr {
]]
for _, attr in ipairs(types.attributes) do
	index_content = index_content .. "                        td(item." .. attr[2] .. ")\n"
end
index_content = index_content
	.. [[                        td {
                            a(href: "/]]
	.. classLower
	.. [[s/${item.]]
	.. idName
	.. [[}", 'Ver')
                            span(' | ')
                            a(href: "/]]
	.. classLower
	.. [[s/edit/${item.]]
	.. idName
	.. [[}", 'Editar')
                            span(' | ')
                            form(action: "/]]
	.. classLower
	.. [[s/delete/${item.]]
	.. idName
	.. [[}", method: 'POST', style: 'display:inline') {
                                button(type: 'submit', onclick: "return confirm('¿Seguro?')", 'Eliminar')
                            }
                        }
                    }
                }
            }
        }
    
}]]

-- 2. INSERT.TPL (Creación)
local insert_content = [[ layout 'layout.tpl',
        pageTitle: 'Insertar ]] .. class .. [[',
        contentBody: {
        h1('Agregar ]] .. class .. [[')
        form(action: '/]] .. classLower .. [[s/add', method: 'POST') {
]]
for _, attr in ipairs(types.attributes) do
	if not attr[3] then -- No mostrar ID
		local inputType = (attr[2]:lower():find("password") or attr[2]:lower():find("contrasena")) and "password"
			or "text"
		insert_content = insert_content
			.. [[            p {
                label(for: ']]
			.. attr[2]
			.. [[', ']]
			.. attr[2]:gsub("^%l", string.upper)
			.. [[ : ')
                input(type: ']]
			.. inputType
			.. [[', name: ']]
			.. attr[2]
			.. [[', id: ']]
			.. attr[2]
			.. [[')
            }
]]
	end
end
insert_content = insert_content
	.. [[            button(type: 'submit', 'Guardar')
            a(href: '/]]
	.. classLower
	.. [[s', 'Cancelar')
    }
}]]

-- 3. EDIT.TPL (Edición)
local edit_content = [[ layout 'layout.tpl',
  pageTitle: 'Edit ]] .. class .. [[ ',
  contentBody: {
  h1('Editar ]] .. class .. [[')
        form(action: "/]] .. classLower .. [[s/edit/${item.]] .. idName .. [[}", method: 'POST') {
]]
for _, attr in ipairs(types.attributes) do
	if not attr[3] then
		local inputType = (attr[2]:lower():find("password") or attr[2]:lower():find("contrasena")) and "password"
			or "text"
		edit_content = edit_content
			.. [[            p {
                label(for: ']]
			.. attr[2]
			.. [[', ']]
			.. attr[2]:gsub("^%l", string.upper)
			.. [[ : ')
                input(type: ']]
			.. inputType
			.. [[', name: ']]
			.. attr[2]
			.. [[', value: item.]]
			.. attr[2]
			.. [[, id: ']]
			.. attr[2]
			.. [[')
            }
]]
	end
end
edit_content = edit_content
	.. [[            button(type: 'submit', 'Actualizar')
            a(href: '/]]
	.. classLower
	.. [[s', 'Cancelar')
    }
}]]

-- 4. GET.TPL (Detalle)
local get_content = [[layout 'layout.tpl',
    pageTitle:'Detalle de ]] .. class .. [[',
    contentBody: {
        h1('Detalle de ]] .. class .. [[')
        ul {
]]
for _, attr in ipairs(types.attributes) do
	get_content = get_content
		.. "            li { b('"
		.. attr[2]:gsub("^%l", string.upper)
		.. ": '); yield item."
		.. attr[2]
		.. " }\n"
end
get_content = get_content .. [[        }
        a(href: '/]] .. classLower .. [[s', 'Volver')
}]]

-- Ejecutar la escritura
write_file("index.tpl", index_content)
write_file("insert.tpl", insert_content)
write_file("edit.tpl", edit_content)
write_file("get.tpl", get_content)
