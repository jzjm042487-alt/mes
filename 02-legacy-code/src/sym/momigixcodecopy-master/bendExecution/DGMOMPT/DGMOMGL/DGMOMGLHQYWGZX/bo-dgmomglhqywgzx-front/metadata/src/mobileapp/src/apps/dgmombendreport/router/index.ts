
import ListPageComponentComponent from '../pages/list-page-component/list-page-component.component.vue';
import CardPageComponentkvnbComponent from '../pages/card-page-componentkvnb/card-page-componentkvnb.component.vue';
import CardPageComponent8i7cComponent from '../pages/card-page-component8i7c/card-page-component8i7c.component.vue';
import BlankPageComponento2uwComponent from '../pages/blank-page-componento2uw/blank-page-componento2uw.component.vue';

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
        },
        {
            path: 'card-page-componentkvnb',
            component: CardPageComponentkvnbComponent,
            meta: {}
        },
        {
            path: 'card-page-component8i7c',
            component: CardPageComponent8i7cComponent,
            meta: {}
        },
        {
            path: 'blank-page-componento2uw',
            component: BlankPageComponento2uwComponent,
            meta: {}
        }
    ];

export { routerConfig };
