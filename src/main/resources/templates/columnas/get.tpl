layout 'layout.tpl',
    pageTitle:'Detalle de Columna',
    contentBody: {
        h1('Detalle de Columna')
        ul {
            li { b('Id: '); yield item.id }
            li { b('Nombre: '); yield item.nombre }
            li { b('Tipo: '); yield item.tipo }
            li { b('Permisos: '); yield item.permisos }
            li { b('FechaCreacion: '); yield item.fechaCreacion }
            li { b('Metadatos: '); yield item.metadatos }
        }
        a(href: '/columnas', 'Volver')
}