
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, FORM_METADATA_ID_TOKEN, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';
import { WEBAPI_PREFIX_TOKEN } from '@farris/ui-common';

import { FocusInvalidService } from '@farris/command-services';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer1383selectreportuserMultiSelectComponentViewmodel } from '../../viewmodels/multiselectcomponentviewmodel';
import { Modalcontainer1383selectreportuserAboutUsersRepository } from '../../models/aboutusersrepository';
import { Modalcontainer1383selectreportuserLangService } from '../../lang/lang-pipe';

import { Modalcontainer1383selectreportuserMultiSelectComponentViewmodelForm } from '../../viewmodels/form/multiselectcomponentviewmodelform';
import { Modalcontainer1383selectreportuserMultiSelectComponentViewmodelUIState } from '../../viewmodels/uistate/multiselectcomponentviewmodeluistate';
import { Modalcontainer1383selectreportusertoolBarItemClickHandler } from '../../viewmodels/handlers/toolbaritemclickhandler';
import { Modalcontainer1383selectreportusermultiselectcomponentviewmodeltoolBarItemClick1Handler } from '../../viewmodels/handlers/multiselectcomponentviewmodeltoolbaritemclick1handler';
import { Modalcontainer1383selectreportusermultiselectcomponentviewmodeltoolBarItemClick2Handler } from '../../viewmodels/handlers/multiselectcomponentviewmodeltoolbaritemclick2handler';
import { Modalcontainer1383selectreportusertoolBarItemClick2Handler } from '../../viewmodels/handlers/toolbaritemclick2handler';
import { Modalcontainer1383selectreportusermultiselectcomponentviewmodeltoolBarItemClick21Handler } from '../../viewmodels/handlers/multiselectcomponentviewmodeltoolbaritemclick21handler';
import { Modalcontainer1383selectreportusermultiselectcomponentviewmodeltoolBarItemClick3Handler } from '../../viewmodels/handlers/multiselectcomponentviewmodeltoolbaritemclick3handler';
import { Modalcontainer1383selectreportusermultiselectcomponentviewmodelClose1Handler } from '../../viewmodels/handlers/multiselectcomponentviewmodelclose1handler';
import { SelectReportUserFrmControllerService as SelectReportUserFrmControllerService1 } from '../../services/selectreportuser_frm_controller';

@Component({
    selector: 'app-multiselectcomponent',
    templateUrl: './multiselectcomponent.html',
    styleUrls: ['./multiselectcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'selectReportUser-hgfr-component_selectreportuser_multi-select-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer1383selectreportuserAboutUsersRepository },
        Modalcontainer1383selectreportuserLangService,
        { provide: NAMESPACE, useValue: 'selectReportUser-hgfr-component_selectreportuser' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer1383selectreportuserMultiSelectComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer1383selectreportuserMultiSelectComponentViewmodelUIState },
        SelectReportUserFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer1383selectreportuserMultiSelectComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1383selectreportusertoolBarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1383selectreportusermultiselectcomponentviewmodeltoolBarItemClick1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1383selectreportusermultiselectcomponentviewmodeltoolBarItemClick2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1383selectreportusertoolBarItemClick2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1383selectreportusermultiselectcomponentviewmodeltoolBarItemClick21Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1383selectreportusermultiselectcomponentviewmodeltoolBarItemClick3Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1383selectreportusermultiselectcomponentviewmodelClose1Handler, multi: true },
        ]
})
export class Modalcontainer1383selectreportuserMultiSelectComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'flex-fill d-flex flex-row ';
    public viewModel: Modalcontainer1383selectreportuserMultiSelectComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer1383selectreportuserLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
        private sanitizer: DomSanitizer,
        public injector: Injector
    ) {
        super(injector);
        this.lang = localStorage.getItem('languageCode') || "zh-CHS";
        this.viewModel.verifycationChanged.subscribe((verifyInformations: any) => {
            this.focusInvalidService.focusInvalidInput(verifyInformations, this.rootElement);
        });

        if (this.frmI18nSettingService) {
            const i18nSetting = this.frmI18nSettingService.getSetting();
            if (i18nSetting && i18nSetting.languages && i18nSetting.languages.length > 0) {
                i18nSetting.languages.forEach((item) => {
                    this.enabledLanguageList.push({
                        code: item.code,
                        name: item.name
                    });
                });
            } else {
                console.warn("get current enable languages is null. if this occurs,please ensure the form into the framework.");
                this.enabledLanguageList.push({ "code": "en", "name": "English" });
                this.enabledLanguageList.push({ "code": "zh-CHS", "name": "中文简体" });
            }
        }
    }
    ngOnInit() {
            
        if (this.keybindingService) {
            this.viewModel.keybindingMap.forEach((keyBinding, method) => {
                this.keybindingService.register(keyBinding, () => {
                    return this.viewModel[method]();
                });
            });
        }
        this.onFormLoad(); 
    }

    ngAfterViewInit(): void {
        super.ngAfterViewInit();
    }

    ngOnDestroy(): void {
        // 增加表单的自我销毁
        this.context.dispose && this.context.dispose();
        this.context = null;
        this.subscription = null;
        this.declaration = null;
        this.wizardSer = null;
        this.keybindingService = null;
        this.langService = null;
        this.route = null;
        this.router = null;
        this.rootElement = null;
        this.localizationService = null;
        this.frmI18nSettingService = null;
        
        this.focusInvalidService = null;
        this.sanitizer = null;
        this.injector = null;
        this.enabledLanguageList = [];

    }

    handleSizeChange(size: any) {
        this.size = size;
    } 

    public onFormLoad() {
    } 
    pageHeaderToolbarToolbarItems = [{
        "id": "button-save",
        "text": this.langService.transform("modalcontainer_6964_hqyreportwindow_modalcontainer_1383_selectreportuser_button-save", this.lang, "保存"),
        "resourceId": "modalcontainer_6964_hqyreportwindow_modalcontainer_1383_selectreportuser_button-save",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("modalcontainer_6964_hqyreportwindow_modalcontainer_1383_selectreportuser_button-cancel", this.lang, "取消"),
        "resourceId": "modalcontainer_6964_hqyreportwindow_modalcontainer_1383_selectreportuser_button-cancel",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-save': false,
        'button-cancel': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-save': true,
        'button-cancel': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-save': 
                this.viewModel.multiselectcomponentviewmodeltoolBarItemClick3(args);
                this.trigger('selectUser');
                break;
            case 'button-cancel': 
                this.viewModel.multiselectcomponentviewmodelClose1(args);
                break;
        }
    }
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
}