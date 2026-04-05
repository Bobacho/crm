--- @param s string
--- @param sep string
--- @return string[]
local split = function(s, sep)
	local result = {}
	local start = 1
	for i = 1, #s do
		local c = string.sub(s, i, i)
		if c == sep then
			table.insert(result, string.sub(s, start, i))
			start = i
		end
	end
	return result
end

local M = {}
M.path = vim.fn.getreg("%")
local buf = vim.api.nvim_get_current_buf()

local lines = vim.api.nvim_buf_get_lines(buf, 0, -1, true)

M.package = string.match(lines[1], "package (.+);")

M.class = ""
local startLine = 1
for i = 1, #lines do
	local match1 = string.match(lines[i], "public class (.+){")
	if match1 ~= nil then
		if string.sub(match1, -1, -1):byte(1) == 32 then
			match1 = string.sub(match1, 1, -2)
		end
		M.class = match1
		startLine = i + 1
		break
	end
end

M.attributes = {}

local pendingId = false

for i = startLine, #lines - 1 do
	if string.find(lines[i], "@Id") then
		pendingId = true
	else
		local type, value = string.match(lines[i], "private (.+) (.+);")
		if type and value then
			table.insert(M.attributes, { type, value, pendingId })
			pendingId = false
		end
	end
end

M.getIdType = function()
	for i = 1, #M.attributes do
		if M.attributes[i][3] == true then
			return M.attributes[i][1]
		end
	end
	return ""
end

_, _, M.basePath = string.find(M.path, "(.+)/models/(.+)")
return M
