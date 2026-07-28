
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { AboutUsersListFrmControllerService as AboutUsersListFrmControllerService1 } from '../../services/aboutuserslist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootToolBarItemClick31'
})
export class Externalcontainer4890aboutuserslistrootToolBarItemClick31Handler extends CommandHandler {
    constructor(
        public _AboutUsersListFrmControllerService1: AboutUsersListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick3', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/mainId}'
                    ];
            return this.invoke(this._AboutUsersListFrmControllerService1, 'toolBarItemClick3', args, context);
        });

    }
}