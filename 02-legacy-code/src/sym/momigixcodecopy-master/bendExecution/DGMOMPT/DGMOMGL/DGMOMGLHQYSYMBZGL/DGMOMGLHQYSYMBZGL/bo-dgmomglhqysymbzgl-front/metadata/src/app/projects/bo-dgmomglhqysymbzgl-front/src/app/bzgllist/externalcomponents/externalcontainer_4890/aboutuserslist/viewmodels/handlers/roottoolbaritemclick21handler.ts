
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { AboutUsersListFrmControllerService as AboutUsersListFrmControllerService1 } from '../../services/aboutuserslist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootToolBarItemClick21'
})
export class Externalcontainer4890aboutuserslistrootToolBarItemClick21Handler extends CommandHandler {
    constructor(
        public _AboutUsersListFrmControllerService1: AboutUsersListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick2', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._AboutUsersListFrmControllerService1, 'toolBarItemClick2', args, context);
        });

    }
}