 layout 'layout.tpl',
  pageTitle: 'Edit Api ',
  contentBody: {
  h1('Editar Api')
        form(action: "/apis/edit/${item.id}", method: 'POST') {
            p {
                label(for: 'nombre', 'Nombre : ')
                input(type: 'text', name: 'nombre', value: item.nombre, id: 'nombre')
            }
            p {
                label(for: 'link', 'Link : ')
                input(type: 'text', name: 'link', value: item.link, id: 'link')
            }
            p {
                label(for: 'body', 'Body : ')
                input(type: 'text', name: 'body', value: item.body, id: 'body')
            }
            p {
                label(for: 'authentication', 'Authentication : ')
                input(type: 'text', name: 'authentication', value: item.authentication, id: 'authentication')
            }
            button(type: 'submit', 'Actualizar')
            a(href: '/apis', 'Cancelar')
    }
}