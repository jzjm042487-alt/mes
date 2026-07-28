
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 保存命令 */
    @NgDeclaration({
        name: 'SaveClick',
        token: 'GSGLHqyCardForm-5370196333',
        params: {
        }
    })
    public SaveClick() {  }
}