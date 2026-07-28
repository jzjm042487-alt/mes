
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { GSTZLISTFrmControllerService as GSTZLISTFrmControllerService1 } from '../../services/gstzlist_frm_controller';
import { StateMachineService as StateMachineService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClick1'
})
export class rootviewmodeltoolBarItemClick1Handler extends CommandHandler {
    constructor(
        public _GSTZLISTFrmControllerService1: GSTZLISTFrmControllerService1,
        public _StateMachineService1: StateMachineService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._GSTZLISTFrmControllerService1, 'toolBarItemClick', args, context);
        });

        this.addTask('transit', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/action}'
                    ];
            return this.invoke(this._StateMachineService1, 'transit', args, context);
        });

        this.addLink('toolBarItemClick', 'transit', `1==1`);
    }
}