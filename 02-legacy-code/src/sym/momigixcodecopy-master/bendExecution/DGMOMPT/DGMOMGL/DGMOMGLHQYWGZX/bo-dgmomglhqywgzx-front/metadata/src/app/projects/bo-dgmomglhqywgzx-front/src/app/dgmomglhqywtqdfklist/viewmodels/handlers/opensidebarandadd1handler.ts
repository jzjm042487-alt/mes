
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { SidebarService as SidebarService1 } from '@farris/command-services';
import { ListDataService as ListDataService1 } from '@farris/command-services';
import { StateMachineService as StateMachineService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'OpenSidebarAndAdd1'
})
export class OpenSidebarAndAdd1Handler extends CommandHandler {
    constructor(
        public _SidebarService1: SidebarService1,
        public _ListDataService1: ListDataService1,
        public _StateMachineService1: StateMachineService1
    ) {
        super();
    }

    schedule() {
        this.addTask('openSidebar', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._SidebarService1, 'openSidebar', args, context);
        });

        this.addTask('append', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._ListDataService1, 'append', args, context);
        });

        this.addTask('transit', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/transitionAction}'
                    ];
            return this.invoke(this._StateMachineService1, 'transit', args, context);
        });

        this.addLink('openSidebar', 'append', `1==1`);
        this.addLink('append', 'transit', `1==1`);
    }
}