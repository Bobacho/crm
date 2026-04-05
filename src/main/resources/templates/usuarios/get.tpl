layout 'layout.tpl',
    pageTitle:'Detalle de Usuario',
    contentBody: {
        h1('Detalle de Usuario')
        ul {
            li { b('Id: '); yield item.id }
            li { b('NombreUsuario: '); yield item.nombreUsuario }
            li { b('Password: '); yield item.password }
            li { b('Permisos: '); yield item.permisos }
        }
        a(href: '/usuarios?organizacionId=${item.organizacion.id}', 'Volver')
}
