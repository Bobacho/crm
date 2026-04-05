
def usuario = usuarioService.getClass()
               .getClassLoader()
               .loadClass("com.example.crm.models.Usuario")
               .getDeclaredConstructor().newInstance()
/*
usuario.setNombreUsuario("Joaquin")
usuario.setPassword("Jonas")
*/
// Use the service
//def savedUser = usuarioService.add(usuario)

// Explicitly return a string so Groovy doesn't try to 
// use reflection to "dump" the Usuario object to the console
def items = usuarioService.getAll();

items = items.stream().filter(u -> u.getOrganizacion().getId().equals(1)).toList()
items
