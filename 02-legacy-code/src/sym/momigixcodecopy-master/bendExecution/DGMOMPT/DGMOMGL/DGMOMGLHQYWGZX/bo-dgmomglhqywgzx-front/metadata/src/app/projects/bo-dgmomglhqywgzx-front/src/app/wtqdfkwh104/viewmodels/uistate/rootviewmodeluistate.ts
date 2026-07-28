
import { Injectable } from '@angular/core';
import { UIState, NgParam } from '@farris/devkit';

@Injectable()
export class RootViewmodelUIState extends UIState {

    @NgParam({ originalDataType: "Boolean", category: "locale"})
    public show: boolean = false;

    @NgParam({ originalDataType: "String", category: "remote"})
    public bffSysFormConfigId: string = '';

}