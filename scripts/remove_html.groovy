import org.springframework.web.servlet.mvc.method.RequestMappingInfo
import org.springframework.web.bind.annotation.RequestMethod
import org.springframework.http.MediaType



RequestMappingInfo mapping = RequestMappingInfo.paths("/templateHtml")
															.methods(RequestMethod.GET)
															.build();


requestMappingHandlerMapping.unregisterMapping(mapping)
requestMappingHandlerMapping.getHandlerMethods().keySet()
