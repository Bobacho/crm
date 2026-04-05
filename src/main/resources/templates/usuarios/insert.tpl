 layout 'layout.tpl',
        pageTitle: 'Insertar Usuario',
        contentBody: {
        h1('Agregar Usuario')
        form(action: '/usuarios/add', method: 'POST') {
            p {
                label(for: 'nombreUsuario', 'NombreUsuario : ')
                input(type: 'text', name: 'nombreUsuario', id: 'nombreUsuario')
            }
            p {
                label(for: 'password', 'Password : ')
                input(type: 'password', name: 'password', id: 'password')
            }
            p {
                // 1. Label simple sin envolver todo el bloque
                label(for: 'permisos-lista', 'Permisos:')
                
                ul(class: "list-group", id: "permisos-lista") {
                    for(permiso in permisos) {
                        li(class: "list-group-item") {
                            div(class: 'form-check') {
                                // Nota: el ID del checkbox debe ser único
                                input(class: "form-check-input permisos-check", type: 'checkbox', value: permiso, id: "check-${permiso}")
                                label(class: "form-check-label", for: "check-${permiso}", permiso)
                            }
                        }
                    }
                }
                
                // 2. El input hidden FUERA de la estructura de la lista
                input(type: 'hidden', name: 'permisos', id: 'permisos', value: '')
            }
            p {
                input(type: 'hidden', name: 'organizacionId', id: "${organizacionId}", value: "${organizacionId}")
            }
            button(type: 'submit', 'Guardar')
            if(organizacionId != null){
              a(href: "/usuarios?organizacionId=${organizacionId}", 'Cancelar')
            }
            else{
              a(href: '/usuarios', 'Cancelar')
            }
        yieldUnescaped('<script src="/js/usuarios/insert.js"></script>')

    }
}
