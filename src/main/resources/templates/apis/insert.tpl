 layout 'layout.tpl',
        pageTitle: 'Insertar Api',
        contentBody: {
        h1('Agregar Api')
        form(action: '/apis/add', method: 'POST') {
            p {
                label(for: 'nombre', 'Nombre : ')
                input(type: 'text', name: 'nombre', id: 'nombre')
            }
            p {
                label(for: 'link', 'Link : ')
                input(type: 'text', name: 'link', id: 'link')
            }
            p {
                label(for: 'body', 'Body : ')
                input(type: 'text', name: 'body', id: 'body')
            }
            p {
                label(for: 'authentication', 'Authentication : ')
                input(type: 'text', name: 'authentication', id: 'authentication')
            }
            button(type: 'submit', 'Guardar')
            a(href: '/apis', 'Cancelar')
    }
}