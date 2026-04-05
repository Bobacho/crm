layout 'layout.tpl',
    pageTitle:'Detalle de Metadatos',
    contentBody: {
        h1('Detalle de Metadatos')
        ul {
            li { b('Id: '); yield item.id }
            li { b('Nombre: '); yield item.nombre }
            li { b('Catalogo: '); yield item.catalogo }
            li { b('Permisos: '); yield item.permisos }
            li { b('FechaCreacion: '); yield item.fechaCreacion }
        }
        a(href: '/metadatoss', 'Volver')
}