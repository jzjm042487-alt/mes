
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* saveclick */
    @NgDeclaration({
        name: 'saveclick',
        token: 'DedicatedQuantityList-6812851415',
        params: {
            "selectdata": "{UISTATE~/#{root-component}/seldata}"
        }
    })
    public saveclick() {  }
}