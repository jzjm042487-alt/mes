
import { Injectable } from '@angular/core';
import { UIState, NgParam } from '@farris/devkit';

@Injectable()
export class RootViewmodelUIState extends UIState {

    @NgParam({ originalDataType: "Array", category: "locale"})
    public jsseldata: any[] = [];

    @NgParam({ originalDataType: "String", category: "remote"})
    public storid: string = '';

    @NgParam({ originalDataType: "String", category: "remote"})
    public templateid: string = '';

    @NgParam({ originalDataType: "String", category: "remote"})
    public userid: string = '';

}