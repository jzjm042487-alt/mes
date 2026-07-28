
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击保存 */
    @NgDeclaration({
        name: 'saveclick',
        token: 'DGMOMGLSYMHJGLWH-7782907124',
        params: {
        }
    })
    public saveclick() {  }
}