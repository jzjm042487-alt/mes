
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 保存事件 */
    @NgDeclaration({
        name: 'SaveClick',
        token: 'GCJMSYMGCGLWHForm-7759952575',
        params: {
        }
    })
    public SaveClick() {  }
}