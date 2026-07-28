
import { Injectable } from '@angular/core';
import { StateMachine, State, NgState, RenderState, NgRenderState, Action, NgAction } from '@farris/devkit';

@Injectable()
export class RootViewmodelStateMachine extends StateMachine {

    @NgState({
        initialState: true,
        name: "初始"  
    })
    init: State;

    @NgRenderState({
        render: (context: any) => context.state === 'init'
    })
    canView: RenderState;

    @NgRenderState({
        render: (context: any) => context.state === 'init' && context.getData('{DATA~/root-component/momDryingMachineStatus}') === '0'
    })
    canRemove: RenderState;

    @NgRenderState({
        render: (context: any) => context.getData('{DATA~/root-component/momDryingMachineStatus}') === '0' || context.getData('{DATA~/root-component/momDryingMachineStatus}') === '3'
    })
    Canweixiu: RenderState;

    @NgRenderState({
        render: (context: any) => context.state === 'init' && context.getData('{DATA~/root-component/momDryingMachineStatus}') === '0'
    })
    canEdit: RenderState;

    @NgRenderState({
        render: (context: any) => context.state === 'init'
    })
    canAdd: RenderState;

    @NgRenderState({
        render: (context: any) => context.getData('{DATA~/root-component/momDryingMachineStatus}') === '4'
    })
    jxhb: RenderState;

    @NgRenderState({
        render: (context: any) => context.getData('{DATA~/root-component/momDryingMachineStatus}') === '1'
    })
    CanOverhb: RenderState;

    @NgRenderState({
        render: (context: any) => context.getData('{DATA~/root-component/momDryingMachineStatus}') === '1'
    })
    zthb: RenderState;

    @NgRenderState({
        render: (context: any) => context.getData('{DATA~/root-component/momDryingMachineStatus}') === '0'
    })
    Canstarthb: RenderState;

}