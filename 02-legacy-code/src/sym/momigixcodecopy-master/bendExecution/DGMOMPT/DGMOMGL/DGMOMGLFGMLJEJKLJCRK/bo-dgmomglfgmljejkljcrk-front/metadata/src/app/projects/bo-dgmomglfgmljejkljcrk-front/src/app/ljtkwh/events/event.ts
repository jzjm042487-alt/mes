
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击保存 */
    @NgDeclaration({
        name: 'saveclick',
        token: 'LJTKWH-3506662944',
        params: {
        }
    })
    public saveclick() {  }
    /* 存草稿 */
    @NgDeclaration({
        name: 'savecaogao',
        token: 'LJTKWH-3506662989',
        params: {
        }
    })
    public savecaogao() {  }
}