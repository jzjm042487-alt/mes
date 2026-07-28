
import ListPageComponentComponent from '../pages/list-page-component/list-page-component.component.vue';

const routerConfig =
    [
        {
            path: '',
            component: ListPageComponentComponent
        },
        {
            path: 'list-page-component',
            component: ListPageComponentComponent,
            meta: {}
        }
    ];

export { routerConfig };
