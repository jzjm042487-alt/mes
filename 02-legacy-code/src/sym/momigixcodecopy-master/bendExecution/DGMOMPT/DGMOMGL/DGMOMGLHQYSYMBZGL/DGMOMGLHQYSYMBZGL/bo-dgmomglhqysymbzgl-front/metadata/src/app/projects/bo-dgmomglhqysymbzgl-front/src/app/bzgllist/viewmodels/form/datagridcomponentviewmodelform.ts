
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '班组管理',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momTeamCode',
        name: "{{momTeamCode_6faf0d8b_1ua1}}",
        binding: 'momTeamCode',
        updateOn: 'blur',
        defaultI18nValue: '班组编码',
    })
    momTeamCode: FormControl;

    @NgFormControl({
        id: 'momTeamName',
        name: "{{momTeamName_64853c70_fthw}}",
        binding: 'momTeamName',
        updateOn: 'blur',
        defaultI18nValue: '班组名称',
    })
    momTeamName: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_cb87425a_xlfb}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_cb87425a_ytd2}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_cb87425a_h4rs}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_cb87425a_h6qo}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momAssociatedFactory.momMomAssociatedFactory_MomFactoryName',
        name: "{{momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_3eed0a77_sn4e}}",
        binding: 'momAssociatedFactory.momMomAssociatedFactory_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '工厂名称',
    })
    momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'momAssociatedWorkCenter.momAssociatedWorkCenter_MomWorkCenterName',
        name: "{{momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_bdffd86a_5ni6}}",
        binding: 'momAssociatedWorkCenter.momAssociatedWorkCenter_MomWorkCenterName',
        updateOn: 'blur',
        defaultI18nValue: '工作中心名称',
    })
    momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName: FormControl;

    @NgFormControl({
        id: 'momProductionLine.momProductionLine_MomLineName',
        name: "{{momProductionLine_MomProductionLine_MomLineName_e2081a7a_lvad}}",
        binding: 'momProductionLine.momProductionLine_MomLineName',
        updateOn: 'blur',
        defaultI18nValue: '产线名称',
    })
    momProductionLine_MomProductionLine_MomLineName: FormControl;

    @NgFormControl({
        id: 'workshopCode',
        name: "{{workshopCode_11d37cf6_363f}}",
        binding: 'workshopCode',
        updateOn: 'change',
        defaultI18nValue: '车间编码',
    })
    workshopCode: FormControl;

}