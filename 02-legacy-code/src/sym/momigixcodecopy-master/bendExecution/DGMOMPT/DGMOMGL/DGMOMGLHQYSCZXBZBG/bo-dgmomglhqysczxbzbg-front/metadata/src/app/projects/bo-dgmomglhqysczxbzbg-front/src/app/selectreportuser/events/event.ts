
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 报工人确认 */
    @NgDeclaration({
        name: 'selectUser',
        token: 'selectReportUser-4737607817',
        params: {
            "selectdatas": "{UISTATE~/#{root-component}/userwindow}"
        }
    })
    public selectUser() {  }
}