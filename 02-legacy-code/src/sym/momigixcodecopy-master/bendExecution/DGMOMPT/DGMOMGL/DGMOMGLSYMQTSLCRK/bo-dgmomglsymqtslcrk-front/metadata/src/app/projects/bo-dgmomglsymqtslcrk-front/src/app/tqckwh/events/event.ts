
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击保存 */
    @NgDeclaration({
        name: 'saveclick',
        token: 'TQCKWH-6797601017',
        params: {
        }
    })
    public saveclick() {  }
    /* 存草稿 */
    @NgDeclaration({
        name: 'cuncaogao',
        token: 'TQCKWH-6797603854',
        params: {
        }
    })
    public cuncaogao() {  }
}