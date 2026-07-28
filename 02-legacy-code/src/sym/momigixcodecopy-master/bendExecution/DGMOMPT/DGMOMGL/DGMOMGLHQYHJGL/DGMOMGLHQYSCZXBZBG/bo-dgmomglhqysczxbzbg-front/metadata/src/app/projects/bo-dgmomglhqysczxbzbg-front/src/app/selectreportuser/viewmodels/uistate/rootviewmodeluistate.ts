
import { Injectable } from '@angular/core';
import { UIState, NgParam } from '@farris/devkit';

@Injectable()
export class RootViewmodelUIState extends UIState {

    @NgParam({ originalDataType: "Array", category: "locale"})
    public userwindow: any[] = [];

    @NgParam({ originalDataType: "String", category: "locale"})
    public userids: string = '';

}