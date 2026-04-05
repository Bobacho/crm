 layout 'layout.tpl',
  pageTitle: 'Edit Columna ',
  contentBody: {
  h1('Editar Columna')
        form(action: "/columnas/edit/${item.id}", method: 'POST') {
            p {
                label(for: 'nombre', 'Nombre : ')
                input(type: 'text', name: 'nombre', value: item.nombre, id: 'nombre')
            }
            p {
                label(for: 'tipo', 'Tipo : ')
                input(type: 'text', name: 'tipo', value: item.tipo, id: 'tipo')
            }
            p {
                label(for: 'permisos', 'Permisos : ')
                input(type: 'text', name: 'permisos', value: item.permisos, id: 'permisos')
            }
            p {
                label(for: 'fechaCreacion', 'FechaCreacion : ')
                input(type: 'text', name: 'fechaCreacion', value: item.fechaCreacion, id: 'fechaCreacion')
            }
            p {
                label(for: 'metadatos', 'Metadatos : ')
                input(type: 'text', name: 'metadatos', value: item.metadatos, id: 'metadatos')
            }
            button(type: 'submit', 'Actualizar')
            a(href: '/columnas', 'Cancelar')
    }
}