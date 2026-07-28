
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击保存 */
    @NgDeclaration({
        name: 'SaveClick',
        token: 'DGMOMGLHQYWGJTCard-284614675',
        params: {
        }
    })
    public SaveClick() {  }
}