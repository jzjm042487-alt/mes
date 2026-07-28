
import { UIState, UIStatePropMeta, ControlStatePropMeta } from '@farris/mobile-devkit';

/**
 * 表单UIState
 */
export class ListPageComponentUIState extends  UIState {

    @UIStatePropMeta({
        stateName: 'listaviewState'
    })
    public listaviewState: any = { refreshLoading: false, loadMoreLoading: false, loadMoreFinished: false };
    @UIStatePropMeta({
        stateName: 'searchState'
    })
    public searchState: any = { keyword: '' };
    @UIStatePropMeta({
        stateName: 'filterState'
    })
    public filterState : any = { filters: '' };
    @UIStatePropMeta({
        stateName: 'tabState'
    })
    public tabState: any = { currentTab: '' };

    @UIStatePropMeta({
        stateName: 'productionLineCode'
    })
    public productionLineCode: string = '';

    @UIStatePropMeta({
        stateName: 'lineid'
    })
    public lineid: string = '';

    @UIStatePropMeta({
        stateName: 'pageTitle'
    })
    public pageTitle: string = '扫码报工';

    @UIStatePropMeta({
        stateName: 'tabFilters'
    })
    public tabFilters: any = {"tab-page":null};

}
