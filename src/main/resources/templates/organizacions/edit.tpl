 layout 'layout.tpl',
  pageTitle: 'Edit Organizacion ',
  contentBody: {
  h1('Editar Organizacion')
        form(action: "/organizacions/edit/${item.id}", method: 'POST') {
            p {
                label(for: 'nombre', 'Nombre : ')
                input(type: 'text', name: 'nombre', value: item.nombre, id: 'nombre')
            }
            button(type: 'submit', 'Actualizar')
            a(href: '/organizacions', 'Cancelar')
    }
}