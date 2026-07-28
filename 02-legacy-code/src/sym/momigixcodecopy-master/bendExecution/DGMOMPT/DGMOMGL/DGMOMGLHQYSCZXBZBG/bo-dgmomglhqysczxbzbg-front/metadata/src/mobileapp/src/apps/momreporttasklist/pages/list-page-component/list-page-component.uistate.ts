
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
        stateName: 'senddatas'
    })
    public senddatas: string = '';

    @UIStatePropMeta({
        stateName: 'pageTitle'
    })
    public pageTitle: string = '报工任务列表';

    @UIStatePropMeta({
        stateName: 'tabFilters'
    })
    public tabFilters: any = {"tab-page":[{"filterField":"reportStatus","value":"YBG","lbracket":"","rbracket":"","relation":0,"compare":0,"expresstype":0}],"TabPage-2f9r":[{"filterField":"reportStatus","value":"WBG","lbracket":"","rbracket":"","relation":0,"compare":0,"expresstype":0}]};

}
