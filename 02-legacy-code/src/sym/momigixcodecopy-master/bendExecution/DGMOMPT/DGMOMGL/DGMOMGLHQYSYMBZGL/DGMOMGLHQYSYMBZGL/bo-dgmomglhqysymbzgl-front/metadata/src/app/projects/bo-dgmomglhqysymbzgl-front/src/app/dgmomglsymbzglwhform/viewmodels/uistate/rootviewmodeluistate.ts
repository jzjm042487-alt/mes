
import { Injectable } from '@angular/core';
import { UIState, NgParam } from '@farris/devkit';

@Injectable()
export class RootViewmodelUIState extends UIState {

    @NgParam({ originalDataType: "String", category: "remote"})
    public momAffFactory: string = '';

    @NgParam({ originalDataType: "String", category: "remote"})
    public momWorkCenterId: string = '';

}