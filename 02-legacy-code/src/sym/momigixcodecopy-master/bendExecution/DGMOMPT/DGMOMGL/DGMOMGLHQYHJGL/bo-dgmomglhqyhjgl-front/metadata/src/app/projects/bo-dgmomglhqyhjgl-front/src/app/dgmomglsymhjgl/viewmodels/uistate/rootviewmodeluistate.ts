
import { Injectable } from '@angular/core';
import { UIState, NgParam } from '@farris/devkit';

@Injectable()
export class RootViewmodelUIState extends UIState {

    @NgParam({ originalDataType: "String", category: "locale"})
    public originalFilterConditionList: string = '';

    @NgParam({ originalDataType: "String", category: "locale"})
    public applymomwarehouseId: string = '';

    @NgParam({ originalDataType: "String", category: "locale"})
    public applymomReservoirAreaId: string = '';

    @NgParam({ originalDataType: "String", category: "locale"})
    public ckmxarrlength: string = '';

    @NgParam({ originalDataType: "Boolean", category: "locale"})
    public StopHB: boolean = false;

    @NgParam({ originalDataType: "Boolean", category: "locale"})
    public GoHB: boolean = false;

}