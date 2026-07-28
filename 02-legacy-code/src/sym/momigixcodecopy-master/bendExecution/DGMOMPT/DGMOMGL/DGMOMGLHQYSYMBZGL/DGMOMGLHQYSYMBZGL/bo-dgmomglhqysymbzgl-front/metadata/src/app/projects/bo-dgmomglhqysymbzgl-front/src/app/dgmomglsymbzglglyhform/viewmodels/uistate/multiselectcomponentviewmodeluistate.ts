
import { Injectable } from '@angular/core';
import { UIState, NgParam } from '@farris/devkit';

@Injectable()
export class MultiSelectComponentViewmodelUIState extends UIState {

    @NgParam({ originalDataType: "String", category: "locale"})
    public employeeIds: string = '';

}