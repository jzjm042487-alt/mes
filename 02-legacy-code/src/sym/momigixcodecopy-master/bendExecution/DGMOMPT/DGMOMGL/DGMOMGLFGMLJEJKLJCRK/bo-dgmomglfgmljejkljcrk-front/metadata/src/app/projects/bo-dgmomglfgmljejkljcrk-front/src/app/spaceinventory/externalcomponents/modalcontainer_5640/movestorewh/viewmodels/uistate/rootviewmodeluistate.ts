
import { Injectable } from '@angular/core';
import { UIState, NgParam } from '@farris/devkit';

@Injectable()
export class Modalcontainer5640movestorewhRootViewmodelUIState extends UIState {

    @NgParam({ originalDataType: "String", category: "remote"})
    public momstoreid: string = '';

    @NgParam({ originalDataType: "String", category: "remote"})
    public momjobnumberplanid: string = '';

    @NgParam({ originalDataType: "String", category: "remote"})
    public originalid: string = '';

    @NgParam({ originalDataType: "String", category: "remote"})
    public reservoirareaid: string = '';

}