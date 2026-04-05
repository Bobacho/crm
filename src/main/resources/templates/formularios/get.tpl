layout 'layout.tpl',
    pageTitle:'Detalle de Formulario',
    contentBody: {
        h1('Detalle de Formulario')
        ul {
            li { b('Id: '); yield item.id }
            li { b('Nombre: '); yield item.nombre }
            li { b('Permisos: '); yield item.permisos }
            li { b('HtmlUrl: '); yield item.htmlUrl }
            li { b('FechaCreacion: '); yield item.fechaCreacion }
        }
        a(href: '/formularios', 'Volver')
}