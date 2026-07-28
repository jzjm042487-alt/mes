
import { Injectable } from '@angular/core';
import { UIState, NgParam } from '@farris/devkit';

@Injectable()
export class RootViewmodelUIState extends UIState {

    @NgParam({ originalDataType: "String", category: "remote"})
    public momjobnumberplanidck: string = '';

    @NgParam({ originalDataType: "String", category: "remote"})
    public momstoreidck: string = '';

    @NgParam({ originalDataType: "String", category: "remote"})
    public reservoirareaidck: string = '';

}