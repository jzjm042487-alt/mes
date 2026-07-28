
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击保存刷新加载 */
    @NgDeclaration({
        name: 'SaveClick',
        token: 'DesignatedWeldingMaterialSubstitution-5024865559',
        params: {
        }
    })
    public SaveClick() {  }
}