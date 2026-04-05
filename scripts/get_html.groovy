import java.io.StringWriter
import org.springframework.web.servlet.mvc.method.RequestMappingInfo
import org.springframework.web.bind.annotation.RequestMethod
import org.springframework.http.MediaType
import org.springframework.web.bind.annotation.ResponseBody


class TemplateHandler {
    // Definimos la propiedad para guardar el configurer
    private final groovyMarkupConfig

    // Lo recibimos en el constructor
    TemplateHandler(groovyMarkupConfig) {
        this.groovyMarkupConfig = groovyMarkupConfig
    }
		@ResponseBody
    String render() {
        // Importante: El model debe existir (puedes pasarlo como parámetro o definirlo)
        def model = [nombre: "Usuario"] 
        
        // El path suele ser relativo al 'resourceLoaderPath' configurado en el bean
        // Si tu configurer apunta a 'templates/', usa solo 'home/index'
        File file = new File("./src/main/resources/templates/layout.tpl")
        
        def engine = groovyMarkupConfig.getTemplateEngine()
        def template = engine.createTemplate(file)
        
        StringWriter strWriter = new StringWriter()
        template.make(model).writeTo(strWriter)
        return strWriter.toString()
    }
}

// 1. Pasamos el bean existente 'groovyMarkupConfigurer' al crear la instancia
TemplateHandler handler = new TemplateHandler(groovyMarkupConfigurer)

// 2. Registro del mapping (asegúrate de que el método coincida exactamente)
RequestMappingInfo mapping = RequestMappingInfo.paths("/templateHtml")
                                               .methods(RequestMethod.GET)
                                               .build()

requestMappingHandlerMapping.registerMapping(mapping, handler, handler.getClass().getMethod("render"))

requestMappingHandlerMapping.getHandlerMethods().keySet()

