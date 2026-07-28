
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { AboutUsersListFrmControllerService as AboutUsersListFrmControllerService1 } from '../../services/aboutuserslist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick'
})
export class Externalcontainer4890aboutuserslisttoolBarItemClickHandler extends CommandHandler {
    constructor(
        public _AboutUsersListFrmControllerService1: AboutUsersListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._AboutUsersListFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}