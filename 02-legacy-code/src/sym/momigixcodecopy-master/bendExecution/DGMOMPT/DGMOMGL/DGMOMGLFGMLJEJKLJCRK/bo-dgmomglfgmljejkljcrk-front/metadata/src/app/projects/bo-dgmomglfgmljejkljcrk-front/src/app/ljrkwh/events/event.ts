
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击保存 */
    @NgDeclaration({
        name: 'saveclick',
        token: 'LJRKWH-639180241',
        params: {
        }
    })
    public saveclick() {  }
    /* 存草稿 */
    @NgDeclaration({
        name: 'savecaogao',
        token: 'LJRKWH-6391807830',
        params: {
        }
    })
    public savecaogao() {  }
}