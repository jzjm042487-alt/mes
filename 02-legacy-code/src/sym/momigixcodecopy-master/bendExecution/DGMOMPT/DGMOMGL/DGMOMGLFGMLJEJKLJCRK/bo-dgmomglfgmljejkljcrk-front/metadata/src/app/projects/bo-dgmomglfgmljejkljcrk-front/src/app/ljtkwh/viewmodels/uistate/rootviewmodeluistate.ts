
import { Injectable } from '@angular/core';
import { UIState, NgParam } from '@farris/devkit';

@Injectable()
export class RootViewmodelUIState extends UIState {

    @NgParam({ originalDataType: "String", category: "remote"})
    public momjobnumberplanidtk: string = '';

    @NgParam({ originalDataType: "String", category: "remote"})
    public momstoreidtk: string = '';

    @NgParam({ originalDataType: "String", category: "remote"})
    public reservoirareaidtk: string = '';

    @NgParam({ originalDataType: "Array", category: "locale"})
    public addlisttableinfo: any[] = [];

}