
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击保存 */
    @NgDeclaration({
        name: 'savsclick',
        token: 'LJPDRWWH-542049929',
        params: {
        }
    })
    public savsclick() {  }
}