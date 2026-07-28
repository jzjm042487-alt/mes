
import CardPageComponentComponent from '../pages/card-page-component/card-page-component.component.vue';

const routerConfig =
    [
        {
            path: '',
            component: CardPageComponentComponent
        },
        {
            path: 'card-page-component',
            component: CardPageComponentComponent,
            meta: {}
        }
    ];

export { routerConfig };
