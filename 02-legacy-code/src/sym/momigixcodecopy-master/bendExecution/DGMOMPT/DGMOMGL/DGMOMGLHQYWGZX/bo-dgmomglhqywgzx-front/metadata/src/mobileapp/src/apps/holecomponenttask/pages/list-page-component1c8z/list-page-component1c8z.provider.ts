
import {
    StaticProvider, Injector, Repository,
    ViewModel, BindingData, UIState, StateMachine, Form, ViewModelContext, COMMAND_HANDLERS_TOKEN
} from '@farris/mobile-devkit';
import { BEF_VIEWMODEL_PROVIDERS } from '@farris/mobile-bef';
import {
    LoadDataService,
    RemoveDataService,
    RouterService,
    CreateDataService,
    COMMAND_SERVICES_VIEWMODEL_PROVIDERS,
    CommandService,SaveDataService,
    CancelDataService,
    ApproveService,
    StateMachineService,
    AttachmentService,
    EditDataService,
    UpdateDataService,
    CcWorkService,
    ValidatorServices,
    BusinessAttachmentService,
    CheckDataService,
    DiscussionGroupService,
    DialogService,
    LoadingService,
    NotifyService,
    ToastService,
    JsBridgeService,
    VoVariableService,
    UIDataService
} from '@farris/mobile-command-services';
import { ModelRepository } from '../../models/model.repository'
import { DGMOMBendReportMfrmControllerService as DGMOMBendReportMfrmControllerService1 } from "../../services/holecomponenttask_mfrm_controller";

import { ListPageComponent1c8zForm } from "./list-page-component1c8z.form";
import { ListPageComponent1c8zUIState } from "./list-page-component1c8z.uistate";
import { ListPageComponent1c8zStateMachine } from "./list-page-component1c8z.statemachine";
import { ListPageComponent1c8zViewModel } from "./list-page-component1c8z.viewmodel";
import { LoadPageForList1c8zHandler } from "./handlers/loadpageforlist1c8z.handler";
import { LoadDataForList1c8zHandler } from "./handlers/loaddataforlist1c8z.handler";
import { OpenCardAndAdd1c8zHandler } from "./handlers/opencardandadd1c8z.handler";
import { OpenCardAndEdit1c8zHandler } from "./handlers/opencardandedit1c8z.handler";
import { RemoveById1c8zHandler } from "./handlers/removebyid1c8z.handler";
import { RemoveByIds1c8zHandler } from "./handlers/removebyids1c8z.handler";
import { GoBack1c8zHandler } from "./handlers/goback1c8z.handler";
import { Listpageviewmodel1c8zmysendcode1Handler } from "./handlers/listpageviewmodel1c8zmysendcode1.handler";
import {ListPageComponent1c8zBindingData} from "./list-page-component1c8z.bindingdata";

export const ListPageComponent1c8zProvider: StaticProvider[] = [
    { provide: Repository, useExisting: ModelRepository, deps: []},
    { provide: BindingData, useClass: ListPageComponent1c8zBindingData, deps: []},
    { provide: UIState, useClass: ListPageComponent1c8zUIState, deps: []},
    { provide: StateMachine, useClass: ListPageComponent1c8zStateMachine, deps: []},
    { provide: Form, useClass: ListPageComponent1c8zForm, deps: [ViewModelContext ] },
    { provide: ViewModel, useClass: ListPageComponent1c8zViewModel, deps: [Injector] },
    { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadPageForList1c8zHandler, deps: [CommandService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadDataForList1c8zHandler, deps: [LoadDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: OpenCardAndAdd1c8zHandler, deps: [RouterService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: OpenCardAndEdit1c8zHandler, deps: [RouterService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: RemoveById1c8zHandler, deps: [RemoveDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: RemoveByIds1c8zHandler, deps: [RemoveDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: GoBack1c8zHandler, deps: [RouterService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: Listpageviewmodel1c8zmysendcode1Handler, deps: [DGMOMBendReportMfrmControllerService1], multi: true},
    { provide: DGMOMBendReportMfrmControllerService1, useClass: DGMOMBendReportMfrmControllerService1, deps: [ViewModelContext]},
].concat(COMMAND_SERVICES_VIEWMODEL_PROVIDERS).concat(BEF_VIEWMODEL_PROVIDERS);