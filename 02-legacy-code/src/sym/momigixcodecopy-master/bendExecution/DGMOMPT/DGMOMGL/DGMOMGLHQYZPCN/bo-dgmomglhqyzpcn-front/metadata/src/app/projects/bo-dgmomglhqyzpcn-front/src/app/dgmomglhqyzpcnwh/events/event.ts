
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击保存 */
    @NgDeclaration({
        name: 'saveclick',
        token: 'DGMOMGLHQYZPCNWH-1164704008',
        params: {
        }
    })
    public saveclick() {  }
}