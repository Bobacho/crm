 layout 'layout.tpl',
  pageTitle: 'Edit Usuario ',
  contentBody: {
  h1('Editar Usuario')
        form(action: "/usuarios/edit/${item.id}", method: 'POST') {
            p {
                label(for: 'nombreUsuario', 'NombreUsuario : ')
                input(type: 'text', name: 'nombreUsuario', value: item.nombreUsuario, id: 'nombreUsuario')
            }
            p {
                label(for: 'password', 'Password : ')
                input(type: 'password', name: 'password', value: item.password, id: 'password')
            }
            p {
                label(for: 'permisos', 'Permisos : ')
                input(type: 'text', name: 'permisos', value: item.permisos, id: 'permisos')
            }
            button(type: 'submit', 'Actualizar')
            a(href: '/usuarios', 'Cancelar')
    }
}