 layout 'layout.tpl',
  pageTitle: 'Edit Metadatos ',
  contentBody: {
  h1('Editar Metadatos')
        form(action: "/metadatoss/edit/${item.id}", method: 'POST') {
            p {
                label(for: 'nombre', 'Nombre : ')
                input(type: 'text', name: 'nombre', value: item.nombre, id: 'nombre')
            }
            p {
                label(for: 'catalogo', 'Catalogo : ')
                input(type: 'text', name: 'catalogo', value: item.catalogo, id: 'catalogo')
            }
            p {
                label(for: 'permisos', 'Permisos : ')
                input(type: 'text', name: 'permisos', value: item.permisos, id: 'permisos')
            }
            p {
                label(for: 'fechaCreacion', 'FechaCreacion : ')
                input(type: 'text', name: 'fechaCreacion', value: item.fechaCreacion, id: 'fechaCreacion')
            }
            button(type: 'submit', 'Actualizar')
            a(href: '/metadatoss', 'Cancelar')
    }
}