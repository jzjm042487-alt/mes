
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击保存 */
    @NgDeclaration({
        name: 'SaveClick',
        token: 'GCJMHQYJDGLCardForm-8491891945',
        params: {
        }
    })
    public SaveClick() {  }
}