 layout 'layout.tpl',
  pageTitle: 'Edit Record ',
  contentBody: {
  h1('Editar Record')
        form(action: "/records/edit/${item.id}", method: 'POST') {
            p {
                label(for: 'valor', 'Valor : ')
                input(type: 'text', name: 'valor', value: item.valor, id: 'valor')
            }
            p {
                label(for: 'fechaCreacion', 'FechaCreacion : ')
                input(type: 'text', name: 'fechaCreacion', value: item.fechaCreacion, id: 'fechaCreacion')
            }
            button(type: 'submit', 'Actualizar')
            a(href: '/records', 'Cancelar')
    }
}