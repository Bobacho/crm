layout 'layout.tpl',
    pageTitle:'Detalle de Grafica',
    contentBody: {
        h1('Detalle de Grafica')
        ul {
            li { b('Id: '); yield item.id }
            li { b('Nombre: '); yield item.nombre }
            li { b('Permisos: '); yield item.permisos }
            li { b('FechaCreacion: '); yield item.fechaCreacion }
            li { b('HtmlUrl: '); yield item.htmlUrl }
        }
        a(href: '/graficas', 'Volver')
}