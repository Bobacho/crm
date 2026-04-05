-- If no model path provided, try to use extract_types (neovim mode)
package.loaded["./extract_types"] = nil
local package, basePath, class, classLower, idType, attributes

local types = require("./extract_types")
package = types.package
basePath = types.basePath
class = types.class
attributes = types.attributes
idType = types.getIdType()

classLower = string.lower(class)

local testResourcesPath = basePath .. "/../../../../../../src/test/resources"
local testJavaPath = basePath .. "/../../../../../../src/test/java/com/example/crm"
--[[
-- 1. application.properties
local appPropsFile = io.open(testResourcesPath .. "/application.properties", "w")
local propsLines = {
	"spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1;MODE=PostgreSQL",
	"spring.datasource.driverClassName=org.h2.Driver",
	"spring.datasource.username=sa",
	"spring.datasource.password=",
	"spring.jpa.database-platform=org.hibernate.dialect.H2Dialect",
	"spring.jpa.hibernate.ddl-auto=create-drop",
	"spring.jpa.show-sql=true",
	"spring.h2.console.enabled=true",
}
for i = 1, #propsLines do
	appPropsFile:write(propsLines[i] .. "\n")
end
io.close(appPropsFile)

-- 2. TestConfig.java
local configFile = io.open(testJavaPath .. "/TestConfig.java", "w")
local configLines = {
	"package com.example.crm;",
	"",
	"import org.springframework.boot.test.context.TestConfiguration;",
	"import org.springframework.context.annotation.Bean;",
	"import org.springframework.data.domain.Pageable;",
	"import org.springframework.data.domain.PageRequest;",
	"import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;",
	"import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseType;",
	"import javax.sql.DataSource;",
	"import java.util.concurrent.Executor;",
	"import java.util.concurrent.ForkJoinPool;",
	"",
	"@TestConfiguration(proxyBeanMethods = false)",
	"public class TestConfig {",
	"",
	"    @Bean",
	"    public DataSource dataSource() {",
	"        return new EmbeddedDatabaseBuilder()",
	"            .setType(EmbeddedDatabaseType.H2)",
	'            .setName("testdb;MODE=PostgreSQL")',
	"            .build();",
	"    }",
	"",
	"    @Bean",
	"    public Executor dbExecutor() {",
	"        return new ForkJoinPool();",
	"    }",
	"}",
}
for i = 1, #configLines do
	configFile:write(configLines[i] .. "\n")
end
io.close(configFile)

os.execute("mkdir -p " .. string.format(testJavaPath .. "/dummy"))
--]]
-- 3. DummyData.java
local dummyDataFile = io.open(string.format(testJavaPath .. "/dummy" .. "/DummyData%s.java", class), "w")
local dummyLines = {
	"package com.example.crm.dummy;",
	"",
	"import com.example.crm.models.*;",
	"import java.time.LocalDateTime;",
	"import java.util.*;",
	"",
	string.format("public class DummyData%s {", class),
	"",
	string.format("    public static %s create() {", class),
	string.format("        %s item = new %s();", class, class),
	"        item.setId(1);",
	"        item.setFechaCreacion(LocalDateTime.now());",
	"        return item;",
	"    }",
	"",
	string.format("    public static List<%s> createList(int size) {", class),
	"        List<" .. class .. "> list = new ArrayList<>();",
	"        for (int i = 1; i <= size; i++) {",
	string.format("            %s item = new %s();", class, class),
	"            item.setId(i);",
	"            item.setFechaCreacion(LocalDateTime.now());",
	"            list.add(item);",
	"        }",
	"        return list;",
	"    }",
	"}",
}
for i = 1, #dummyLines do
	dummyDataFile:write(dummyLines[i] .. "\n")
end
io.close(dummyDataFile)

-- 4. ControllerTest.java
local ctrlTestFile = io.open(testJavaPath .. "/controllers/" .. class .. "ControllerTest.java", "w")
package = string.gsub(package, "models.", "")
local ctrlTestLines = {
	string.format("package %s.controllers;", package),
	"",
	[[
		import org.junit.jupiter.api.Test;
		import org.springframework.beans.factory.annotation.Autowired;
		import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
		import org.springframework.http.MediaType;
		import org.springframework.test.web.servlet.MockMvc;
		import java.util.Optional;
		import java.util.List;
		import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
		import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
		import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.asyncDispatch;
	]],
	string.format("import com.example.crm.dummy.DummyData%s;", class),
	"",
	[[
		@SpringBootTest
		@AutoConfigureMockMvc
	]],
	"public class " .. class .. "ControllerTest {",
	"",
	"    @Autowired private MockMvc mockMvc;",
	"",
	string.format("@MockitoBean %sService service;", class),
	"",
	"    @Test",
	string.format("    void testGetAll() throws Exception {"),
	string.format('MvcResult mockResult = mockMvc.perform(get("/%ss").contentType(MediaType.TEXT_HTML))', classLower),
	"            .andExpect(status().isOk())",
	"            .andExpect(request().asyncStarted()).andReturn();",
	"            mockMvc.perform(asyncDispatch(mockResult))",
	"            .andExpect(status().isOk())",
	string.format('            .andExpect(view().name("%ss/index"));', classLower),
	"    }",
	"}",
}
for i = 1, #ctrlTestLines do
	ctrlTestFile:write(ctrlTestLines[i] .. "\n")
end
io.close(ctrlTestFile)

-- 5. ServiceTest.java
local svcTestFile = io.open(testJavaPath .. "/services/" .. class .. "ServiceTest.java", "w")
local svcTestLines = {
	string.format("package %s.service;", package),
	"",
	"import org.junit.jupiter.api.Test;",
	"import org.springframework.beans.factory.annotation.Autowired;",
	"import org.springframework.boot.test.context.SpringBootTest;",
	"import org.springframework.context.annotation.Import;",
	"import org.springframework.data.domain.Pageable;",
	"import org.springframework.data.domain.PageRequest;",
	"",
	"import java.util.List;",
	"import java.util.Optional;",
	"import java.util.concurrent.CompletableFuture;",
	"import java.util.concurrent.ExecutionException;",
	"",
	"import com.example.crm.TestConfig;",
	string.format("import com.example.crm.dummy.DummyData%s;", class),
	"",
	"@SpringBootTest",
	"@Import(TestConfig.class)",
	string.format("public class %sServiceTest {", class),
	"",
	string.format("    @Autowired private %sService service;", class),
	string.format("    @Autowired private %sRepository repository;", class),
	"",
	"    @Test",
	"    void testPaginacion() {",
	"        Pageable pageable = PageRequest.of(0, 10);",
	"        for (int i = 0; i < 15; i++) {",
	string.format("            repository.save(DummyData%s.create());", class),
	"        }",
	string.format("        List<%s> page = service.getAll(pageable);", class),
	"        org.junit.jupiter.api.Assertions.assertTrue(page.size() <= 10);",
	"    }",
	"}",
}
for i = 1, #svcTestLines do
	svcTestFile:write(svcTestLines[i] .. "\n")
end
io.close(svcTestFile)

print("=== Test generation complete! ===")
